import React from "react";
import ApiService from "../services/apiService";

class BusinessProfile extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      profile: null,
      loading: true,
      error: null,
      editMode: false,
      formData: {},
    };
  }

  async componentDidMount() {
    if (!this.props.user || !this.props.user.email) {
      this.setState({ error: "User not logged in.", loading: false });
      return;
    }
    try {
      const response = await ApiService.getBusinessProfile(
        this.props.user.email
      );
      this.setState({ profile: response, loading: false, formData: response });
    } catch (error) {
      this.setState({
        error: "Failed to fetch business profile.",
        loading: false,
      });
    }
  }

  handleChange = (e) => {
    const { name, value } = e.target;
    this.setState((prevState) => ({
      formData: { ...prevState.formData, [name]: value },
    }));
  };

  handleEditToggle = () => {
    this.setState((prevState) => ({ editMode: !prevState.editMode }));
  };

  handleSave = async (e) => {
    e.preventDefault();
    try {
      const updatedProfile = await ApiService.updateProfile(
        this.state.formData
      );
      this.setState({ profile: updatedProfile, editMode: false });
      alert("Profile updated successfully!");
    } catch (error) {
      alert("Error updating profile: " + error.message);
    }
  };

  render() {
    const { profile, loading, error, editMode, formData } = this.state;
    if (loading) return <p>Loading...</p>;
    if (error) return <p>{error}</p>;
    return (
      <div>
        <h1>Business Profile</h1>
        {!editMode ? (
          <div>
            <p>
              <strong>Email:</strong> {profile.email}
            </p>
            <p>
              <strong>Business Name:</strong> {profile.businessName}
            </p>
            <p>
              <strong>Business Address:</strong> {profile.businessAddress}
            </p>
            <p>
              <strong>Mobile Number:</strong> {profile.mobileNumber}
            </p>
            <p>
              <strong>Business Type:</strong> {profile.businessType}
            </p>
            <button onClick={this.handleEditToggle}>Edit Profile</button>
          </div>
        ) : (
          <form onSubmit={this.handleSave}>
            <div>
              <label>Email:</label>
              <input
                type="email"
                name="email"
                value={formData.email || ""}
                disabled
              />
            </div>
            <div>
              <label>Business Name:</label>
              <input
                type="text"
                name="businessName"
                value={formData.businessName || ""}
                onChange={this.handleChange}
                required
              />
            </div>
            <div>
              <label>Business Address:</label>
              <input
                type="text"
                name="businessAddress"
                value={formData.businessAddress || ""}
                onChange={this.handleChange}
                required
              />
            </div>
            <div>
              <label>Mobile Number:</label>
              <input
                type="text"
                name="mobileNumber"
                value={formData.mobileNumber || ""}
                onChange={this.handleChange}
                required
              />
            </div>
            <div>
              <label>Business Type:</label>
              <select
                name="businessType"
                value={formData.businessType || "Retail"}
                onChange={this.handleChange}
              >
                <option value="Retail">Retail</option>
                <option value="Technology">Technology</option>
                <option value="Finance">Finance</option>
                <option value="Healthcare">Healthcare</option>
              </select>
            </div>
            <button type="submit">Save</button>
            <button type="button" onClick={this.handleEditToggle}>
              Cancel
            </button>
          </form>
        )}
      </div>
    );
  }
}

export default BusinessProfile;

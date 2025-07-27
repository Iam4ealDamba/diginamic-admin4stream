export class UserOneModel {
  id: number;
  username: string;
  firstName: string;
  lastName: string;
  email: string;
  role: string;

  constructor(
    id: number,
    username: string,
    firstName: string,
    lastName: string,
    email: string,
    role: string
  ) {
    this.id = id;
    this.username = username;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.role = role;
  }

  get() {
    return {
      id: this.id,
      username: this.username,
      firstName: this.firstName,
      lastName: this.lastName,
      email: this.email,
      role: this.role,
    };
  }
}

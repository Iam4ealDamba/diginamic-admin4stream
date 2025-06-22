export class SubscriberOneModel {
  public id: number;
  public username: string;
  public email: string;
  public role: string;
  public avatar: string;
  public firstName: string;
  public lastName: string;

  constructor(
    id: number,
    username: string,
    email: string,
    role: string,
    avatar: string,
    firstName: string,
    lastName: string
  ) {
    this.id = id;
    this.username = username;
    this.email = email;
    this.role = role;
    this.avatar = avatar;
    this.firstName = firstName;
    this.lastName = lastName;
  }
}

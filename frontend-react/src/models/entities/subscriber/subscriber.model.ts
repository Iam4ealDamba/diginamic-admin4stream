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

export class SubscriberCreateModel {
  public username: string;
  public email: string;
  public password: string;
  public firstName: string;
  public lastName: string;

  constructor(
    username: string,
    firstName: string,
    lastName: string,
    email: string,
    password: string
  ) {
    this.username = username;
    this.email = email;
    this.password = password;
    this.firstName = firstName;
    this.lastName = lastName;
  }
}

export class MemberOneModel {
  public id: number;
  public username: string;
  public firstName: string;
  public lastName: string;
  public email: string;
  public role: string;

  /**
   *
   */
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

export class MemberCreateModel {
  public username: string;
  public firstName: string;
  public lastName: string;
  public email: string;
  public role: string;
  public password: string;

  /**
   *
   */
  constructor(
    username: string,
    firstName: string,
    lastName: string,
    email: string,
    role: string,
    password: string
  ) {
    this.username = username;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.role = role;
    this.password = password;
  }

  get() {
    return {
      username: this.username,
      firstName: this.firstName,
      lastName: this.lastName,
      email: this.email,
      role: this.role,
      password: this.password,
    };
  }
}

export class MemberUpdateModel {
  public username: string;
  public firstName: string;
  public lastName: string;
  public email: string;
  public role: string;

  /**
   *
   */
  constructor(
    username: string,
    firstName: string,
    lastName: string,
    email: string,
    role: string
  ) {
    this.username = username;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.role = role;
  }

  get() {
    return {
      username: this.username,
      firstName: this.firstName,
      lastName: this.lastName,
      email: this.email,
      role: this.role,
    };
  }
}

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
}

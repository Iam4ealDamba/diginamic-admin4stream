// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { serverClient } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const route = apiRoutes.auth.login;
    const body = await req.json();

    let data = (await serverClient.post(route, body)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};

// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import ms from "ms";
import { cookies } from "next/headers";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const route = apiRoutes.auth.login;
    const body = await req.json();

    let data = (await customAxios.post(route, body)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};

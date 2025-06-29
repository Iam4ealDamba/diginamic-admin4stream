// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const POST = async (req: NextRequest) => {
  try {
    const route = apiRoutes.subscribers.base;
    const body = await req.json();
    const data = (await customAxios.post(route, body)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};

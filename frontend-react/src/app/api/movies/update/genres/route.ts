// ||||||||||||||||||||||||||||| Dependances ||||||||||||||||||||||||||||||||||||
import { apiRoutes } from "@/models/routes/routes.model";
import { customAxios } from "@/services/axios.service";
import { NextRequest, NextResponse } from "next/server";

// ||||||||||||||||||||||||||||| Route ||||||||||||||||||||||||||||||||||||
export const PUT = async (req: NextRequest) => {
  try {
    const route = apiRoutes.movies.base + "/update/genres";
    const body = await req.json();
    const data = (await customAxios.put(route, body)).data;
    return NextResponse.json(data);
  } catch (e) {
    return NextResponse.error();
  }
};

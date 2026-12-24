# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START networkservices_v1_networkservices_grpcroute_update]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1
from google.protobuf import field_mask_pb2

client = network_services_v1.NetworkServicesClient()


def update_grpc_route(project_id: str, location_id: str, grpc_route_id: str) -> None:
    """Updates an existing GrpcRoute resource.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Google Cloud region or 'global' location of the GrpcRoute.
        grpc_route_id: The resource ID of the existing GrpcRoute to update.
    """
    route_name = (
        f"projects/{project_id}/locations/{location_id}/grpcRoutes/{grpc_route_id}"
    )

    grpc_route = network_services_v1.GrpcRoute(
        name=route_name,
        description="Updated description for the gRPC route",
        hostnames=["example.com"],
        rules=[
            network_services_v1.GrpcRoute.RouteRule(
                matches=[
                    network_services_v1.GrpcRoute.RouteMatch(
                        method=network_services_v1.GrpcRoute.MethodMatch(
                            grpc_service="helloworld.Greeter",
                            grpc_method="SayHello",
                        )
                    )
                ],
                action=network_services_v1.GrpcRoute.RouteAction(),
            )
        ],
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_grpc_route(
            grpc_route=grpc_route,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated gRPC route: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update GrpcRoute {grpc_route_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkservices_v1_networkservices_grpcroute_update]
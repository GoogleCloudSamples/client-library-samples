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

# [START apigateway_v1_apigatewayservice_gateway_update]
import sys

import google.api_core.exceptions
from google.cloud import apigateway_v1
from google.protobuf import field_mask_pb2

client = apigateway_v1.ApiGatewayServiceClient()


def update_gateway(project_id: str, location_id: str, gateway_id: str) -> None:
    """Updates the display name of an existing API Gateway.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the Gateway.
        gateway_id: The ID of the existing Gateway to update.
    """
    gateway_name = (
        f"projects/{project_id}/locations/{location_id}/gateways/{gateway_id}"
    )

    gateway = apigateway_v1.Gateway(
        name=gateway_name,
        display_name="Updated Gateway",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_gateway(
            gateway=gateway,
            update_mask=update_mask,
        )
        print(f"Waiting for operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Gateway updated: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Default hostname: {response.default_hostname}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update gateway '{gateway_id}' in project "
            f"'{project_id}' location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END apigateway_v1_apigatewayservice_gateway_update]
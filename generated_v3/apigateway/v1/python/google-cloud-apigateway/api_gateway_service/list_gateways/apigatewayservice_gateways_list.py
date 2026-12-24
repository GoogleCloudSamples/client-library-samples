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

# [START apigateway_v1_apigatewayservice_gateways_list]
import sys

import google.api_core.exceptions
from google.cloud import apigateway_v1

client = apigateway_v1.ApiGatewayServiceClient()


def list_gateways(project_id: str, location_id: str) -> None:
    """Lists API Gateway instances in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the gateway is located (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = apigateway_v1.ListGatewaysRequest(
        parent=parent,
    )

    try:
        page_result = client.list_gateways(request=request)
        for gateway in page_result:
            print(f"Gateway name: {gateway.name}")
            print(f"Display name: {gateway.display_name}")
            print(f"State: {gateway.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list gateways in project={project_id}, location={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END apigateway_v1_apigatewayservice_gateways_list]
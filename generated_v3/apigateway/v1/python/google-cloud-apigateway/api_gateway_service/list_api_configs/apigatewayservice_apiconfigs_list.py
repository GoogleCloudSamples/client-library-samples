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

# [START apigateway_v1_apigatewayservice_apiconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import apigateway_v1

client = apigateway_v1.ApiGatewayServiceClient()


def list_api_configs(project_id: str, api_id: str) -> None:
    """Lists API configurations for an API Gateway API.

    Args:
        project_id: The Google Cloud project ID.
        api_id: The caller-specified identifier of the API whose configurations to list. Must reference an existing API.
    """
    parent = f"projects/{project_id}/locations/global/apis/{api_id}"

    request = apigateway_v1.ListApiConfigsRequest(parent=parent)

    try:
        page_result = client.list_api_configs(request=request)
        for api_config in page_result:
            print(f"API Config: {api_config.name}")
            print(f"State: {api_config.state.name}")
            print(f"Display Name: {api_config.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list API configurations for project_id={project_id} api_id={api_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apigateway_v1_apigatewayservice_apiconfigs_list]
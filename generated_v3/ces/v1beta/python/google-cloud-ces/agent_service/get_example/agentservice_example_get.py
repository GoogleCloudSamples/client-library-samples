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

# [START ces_v1beta_agentservice_example_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def get_example(
    project_id: str, location_id: str, app_id: str, example_id: str
) -> None:
    """Retrieves an existing example from a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us').
        app_id: The ID of the CES app containing the example.
        example_id: The ID of the example to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"apps/{app_id}/examples/{example_id}"
    )

    request = ces_v1beta.GetExampleRequest(name=name)

    try:
        response = client.get_example(request=request)
        print(f"Example Name: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Create Time: {response.create_time}")
        print(f"Invalid: {response.invalid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get example project_id={project_id} "
            f"location_id={location_id} app_id={app_id} "
            f"example_id={example_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_example_get]
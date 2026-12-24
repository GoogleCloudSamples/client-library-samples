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

# [START ces_v1beta_agentservice_example_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def delete_example(project_id: str, location_id: str, app_id: str, example_id: str) -> None:
    """Deletes an example from an agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the CES app containing the example.
        example_id: The ID of the example to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/examples/{example_id}"

    try:
        client.delete_example(name=name)
        print(f"Deleted example: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete example {example_id} in project {project_id}, "
            f"location {location_id}, app {app_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_example_delete]
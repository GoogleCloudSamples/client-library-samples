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

# [START ces_v1_agentservice_example_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1
from google.protobuf import field_mask_pb2

client = ces_v1.AgentServiceClient()


def update_example(
    project_id: str, location_id: str, app_id: str, example_id: str
) -> None:
    """Updates an existing Example resource in an app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or 'eu').
        app_id: The ID of the app containing the example.
        example_id: The ID of the example to update.
    """
    example = ces_v1.Example(
        name=f"projects/{project_id}/locations/{location_id}/apps/{app_id}/examples/{example_id}",
        description="Updated example description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_example(
            example=example,
            update_mask=update_mask,
        )
        print(f"Updated example: {response.name}")
        print(f"Updated description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update example {example_id} in app {app_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_example_update]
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

# [START ces_v1_agentservice_example_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def create_example(
    project_id: str, location_id: str, app_id: str, example_id: str
) -> None:
    """Creates an example resource within a CES app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the CES app in which the example is created.
        example_id: The client-assigned ID to use for the example.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    # Leave entry_agent unset so the example is handled by the root agent.
    example = ces_v1.Example(
        display_name="example-display-name",
    )

    try:
        response = client.create_example(
            parent=parent,
            example=example,
            example_id=example_id,
        )
        print(f"Created example: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: create_example failed for project_id={project_id!r}, "
            f"location_id={location_id!r}, app_id={app_id!r}, "
            f"example_id={example_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_example_create]
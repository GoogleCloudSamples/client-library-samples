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

# [START agentregistry_v1_agentregistry_bindings_list]
import sys

import google.api_core.exceptions
from google.cloud import agentregistry_v1

client = agentregistry_v1.AgentRegistryClient()


def list_bindings(project_id: str, location_id: str) -> None:
    """Lists bindings in a specified project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = agentregistry_v1.ListBindingsRequest(parent=parent)

    try:
        bindings = list(client.list_bindings(request=request))
        if not bindings:
            print(f"No bindings found in {parent}.")
        else:
            for binding in bindings:
                print(f"Binding name: {binding.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list bindings for project {project_id!r} in location {location_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END agentregistry_v1_agentregistry_bindings_list]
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

# [START infra-manager_v1_config_resource_get]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def get_resource(
    project_id: str,
    location_id: str,
    deployment_id: str,
    revision_id: str,
    resource_id: str,
) -> None:
    """Retrieves a specific actuated resource from a deployment revision.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: The user-specified ID of the Deployment (for example, 'example-deployment-id').
        revision_id: The server-generated ID of the Revision (for example, 'r-0'). Obtain this from an existing deployment's 'latest_revision' or ListRevisions call.
        resource_id: The server-generated ID of the Resource actuated by Infra Manager. Obtain this from a ListResources call.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deployments/{deployment_id}/revisions/{revision_id}/"
        f"resources/{resource_id}"
    )

    try:
        response = client.get_resource(name=name)
        print(f"Resource retrieved: {response.name}")
        print(f"Resource intent: {response.intent.name}")
        print(f"Resource state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get resource project_id={project_id} "
            f"location_id={location_id} deployment_id={deployment_id} "
            f"revision_id={revision_id} resource_id={resource_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END infra-manager_v1_config_resource_get]
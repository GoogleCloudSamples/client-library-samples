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

# [START infra_manager_v1_config_resources_list]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def list_resources(
    project_id: str, location_id: str, deployment_id: str, revision_id: str
) -> None:
    """Lists resources in an Infrastructure Manager revision.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the deployment is located (for example, 'us-central1').
        deployment_id: The caller-chosen ID of the deployment (for example, 'example-deployment').
        revision_id: The server-generated ID of the revision (for example, 'r-0').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deployments/{deployment_id}/revisions/{revision_id}"
    )

    request = config_v1.ListResourcesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_resources(request=request)
        for resource in page_result:
            print(f"Resource ID: {resource.name}")
            print(f"Intent: {resource.intent.name}")
            print(f"State: {resource.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to list resources for project_id={project_id}, "
            f"location_id={location_id}, deployment_id={deployment_id}, "
            f"revision_id={revision_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_resources_list]
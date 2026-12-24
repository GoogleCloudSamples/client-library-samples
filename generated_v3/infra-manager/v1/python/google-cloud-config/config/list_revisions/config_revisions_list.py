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

# [START infra_manager_v1_config_revisions_list]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def list_revisions(project_id: str, location_id: str, deployment_id: str) -> None:
    """Lists revisions for a deployment in Infrastructure Manager.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the deployment is located (for example, 'us-central1').
        deployment_id: The identifier of an existing deployment (for example, 'example-deployment').
    """
    parent = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    request = config_v1.ListRevisionsRequest(
        parent=parent,
    )

    try:
        response = client.list_revisions(request=request)
        for revision in response:
            print(f"Revision name: {revision.name}")
            print(f"Revision action: {revision.action.name}")
            print(f"Revision create time: {revision.create_time}")
            print(f"Revision state: {revision.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list revisions for project_id={project_id}, "
            f"location_id={location_id}, deployment_id={deployment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_revisions_list]
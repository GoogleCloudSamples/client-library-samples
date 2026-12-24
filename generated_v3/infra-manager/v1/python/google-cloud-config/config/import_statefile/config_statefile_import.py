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

# [START infra-manager_v1_config_import_statefile]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def import_statefile(
    project_id: str, location_id: str, deployment_id: str, lock_id: str
) -> None:
    """Import a state file into an existing locked deployment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the deployment is located (for example, 'us-central1').
        deployment_id: The identifier of the existing deployment (for example, 'example-deployment-id').
        lock_id: Server-generated lock ID verifying that the deployment is locked.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"
    )

    request = config_v1.ImportStatefileRequest(
        parent=parent,
        lock_id=int(lock_id),
    )

    try:
        response = client.import_statefile(request=request)
        print(f"Signed URI: {response.signed_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to import statefile for project_id={project_id}, "
            f"location_id={location_id}, deployment_id={deployment_id}, "
            f"lock_id={lock_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END infra-manager_v1_config_import_statefile]
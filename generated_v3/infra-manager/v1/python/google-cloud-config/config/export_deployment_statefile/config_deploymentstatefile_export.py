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

# [START infra_manager_v1_config_export_deployment_statefile]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def export_deployment_statefile(
    project_id: str, location_id: str, deployment_id: str
) -> None:
    """Exports the Terraform state file of a deployment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: The caller-specified identifier of the deployment whose state file is being exported (for example, 'example-deployment-id').
    """
    parent = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    request = config_v1.ExportDeploymentStatefileRequest(
        parent=parent,
    )

    try:
        response = client.export_deployment_statefile(request=request)
        print(f"Exported statefile signed URI: {response.signed_uri}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to export deployment statefile for project_id={project_id} "
            f"location_id={location_id} deployment_id={deployment_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_export_deployment_statefile]
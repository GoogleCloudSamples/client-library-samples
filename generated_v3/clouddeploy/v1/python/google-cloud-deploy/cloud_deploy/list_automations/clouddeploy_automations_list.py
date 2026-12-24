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

# [START clouddeploy_v1_clouddeploy_automations_list]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def list_automations(project_id: str, delivery_pipeline_id: str, location_id: str) -> None:
    """Lists automations for a Delivery Pipeline.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        delivery_pipeline_id: The ID of the Delivery Pipeline.
        location_id: The Google Cloud region (for example, 'us-central1').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/deliveryPipelines/{delivery_pipeline_id}"
    )

    request = deploy_v1.ListAutomationsRequest(parent=parent)

    try:
        page_result = client.list_automations(request=request)
        for automation in page_result:
            print(f"Automation name: {automation.name}")
            print(f"Create time: {automation.create_time}")
            print(f"Service account: {automation.service_account}")
            print(f"UID: {automation.uid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list automations for project={project_id}, "
            f"location={location_id}, delivery_pipeline={delivery_pipeline_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END clouddeploy_v1_clouddeploy_automations_list]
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

# [START clouddeploy_v1_clouddeploy_automation_get]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1


def get_automation(
    project_id: str,
    automation_id: str,
    location_id: str,
    delivery_pipeline_id: str,
) -> None:
    """Retrieves an Automation resource from Google Cloud Deploy.

    Args:
        project_id: The Google Cloud project ID.
        automation_id: The ID of the Automation.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        delivery_pipeline_id: The ID of the Delivery Pipeline.
    """
    client = deploy_v1.CloudDeployClient()
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deliveryPipelines/{delivery_pipeline_id}/automations/{automation_id}"
    )

    request = deploy_v1.GetAutomationRequest(name=name)

    try:
        response = client.get_automation(request=request)
        print(f"Automation name: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Suspended: {response.suspended}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve automation '{automation_id}' in "
            f"pipeline '{delivery_pipeline_id}', location '{location_id}', "
            f"project '{project_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END clouddeploy_v1_clouddeploy_automation_get]
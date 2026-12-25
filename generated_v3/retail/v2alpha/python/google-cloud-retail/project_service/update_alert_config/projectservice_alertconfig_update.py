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

# [START retail_v2alpha_projectservice_alertconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2alpha
from google.protobuf import field_mask_pb2

client = retail_v2alpha.ProjectServiceClient()


def update_alert_config(project_id: str) -> None:
    """Updates the alert configuration for a project.

    Args:
        project_id: The Google Cloud project ID.
    """
    alert_config = retail_v2alpha.AlertConfig(
        name=f"projects/{project_id}/alertConfig",
        alert_policies=[
            retail_v2alpha.AlertConfig.AlertPolicy(
                alert_group="search-data-quality",
                enroll_status=retail_v2alpha.AlertConfig.AlertPolicy.EnrollStatus.ENROLLED,
                recipients=[
                    retail_v2alpha.AlertConfig.AlertPolicy.Recipient(
                        email_address="notifications@example.com"
                    )
                ],
            )
        ],
    )
    update_mask = field_mask_pb2.FieldMask(paths=["alert_policies"])

    try:
        response = client.update_alert_config(
            alert_config=alert_config,
            update_mask=update_mask,
        )
        print(f"Updated alert configuration: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateAlertConfig request failed for alert configuration in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2alpha_projectservice_alertconfig_update]
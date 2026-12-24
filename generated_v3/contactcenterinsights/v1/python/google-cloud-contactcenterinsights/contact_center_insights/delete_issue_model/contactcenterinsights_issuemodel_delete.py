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

# [START contactcenterinsights_v1_contactcenterinsights_issuemodel_delete]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def delete_issue_model(project_id: str, location_id: str, issue_model_id: str) -> None:
    """Deletes an issue model.

    Args:
        project_id: The Google Cloud Project ID.
        location_id: The Google Cloud region where the issue model is located.
        issue_model_id: The ID of the issue model to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/issueModels/{issue_model_id}"

    try:
        operation = client.delete_issue_model(name=name)
        print("Waiting for operation to complete...")
        operation.result()
        print(f"Deleted issue model: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        if (
            "operation" in locals()
            and operation.operation.done
            and not operation.operation.HasField("error")
            and "neither response nor error set" in str(e)
        ):
            print(f"Deleted issue model: {name}")
        else:
            print(
                f"error: failed to delete issue model {issue_model_id} in "
                f"project={project_id} location={location_id}: {e}",
                file=sys.stderr,
            )
            raise
# [END contactcenterinsights_v1_contactcenterinsights_issuemodel_delete]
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

# [START contactcenterinsights_v1_contactcenterinsights_qascorecardrevision_delete]
import sys

from google.api_core.exceptions import GoogleAPICallError
from google.cloud import contact_center_insights_v1


def delete_qa_scorecard_revision(
    project_id: str, location_id: str, qa_scorecard_id: str, revision_id: str
) -> None:
    """Deletes a QA scorecard revision.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, 'us-central1').
        qa_scorecard_id: The ID of the parent QA scorecard.
        revision_id: The ID of the QA scorecard revision to delete.
    """
    client = contact_center_insights_v1.ContactCenterInsightsClient()

    name = f"projects/{project_id}/locations/{location_id}/qaScorecards/{qa_scorecard_id}/revisions/{revision_id}"

    request = contact_center_insights_v1.DeleteQaScorecardRevisionRequest(
        name=name,
        force=True,
    )

    try:
        client.delete_qa_scorecard_revision(request=request)
        print(f"Deleted QA scorecard revision: {name}")
    except GoogleAPICallError as error:
        print(
            f"error: Failed to delete QA scorecard revision '{name}' "
            f"(project_id={project_id}, location_id={location_id}, "
            f"qa_scorecard_id={qa_scorecard_id}, revision_id={revision_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_qascorecardrevision_delete]
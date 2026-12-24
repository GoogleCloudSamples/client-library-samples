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

# [START contactcenterinsights_v1_contactcenterinsights_qascorecardrevisions_list]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def list_qa_scorecard_revisions(
    project_id: str, location_id: str, qa_scorecard_id: str
) -> None:
    """List QA scorecard revisions in Google Cloud Contact Center Insights.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        qa_scorecard_id: The ID of the QA scorecard to list revisions for, or '-'
          to list across all scorecards.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/qaScorecards/{qa_scorecard_id}"
    )

    request = contact_center_insights_v1.ListQaScorecardRevisionsRequest(
        parent=parent
    )

    try:
        response = client.list_qa_scorecard_revisions(request=request)
        for revision in response:
            print(f"Revision name: {revision.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListQaScorecardRevisions request failed for scorecard "
            f"{qa_scorecard_id} in location {location_id} and project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )
# [END contactcenterinsights_v1_contactcenterinsights_qascorecardrevisions_list]
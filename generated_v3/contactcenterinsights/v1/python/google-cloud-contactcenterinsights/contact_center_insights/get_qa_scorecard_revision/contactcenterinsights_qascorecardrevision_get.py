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

# [START contactcenterinsights_v1_contactcenterinsights_qascorecardrevision_get]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def get_qa_scorecard_revision(
    project_id: str,
    location_id: str,
    qa_scorecard_id: str,
    qa_scorecard_revision_id: str,
) -> None:
    """Retrieve a specific QA scorecard revision.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
        qa_scorecard_id: The ID of the parent QA scorecard.
        qa_scorecard_revision_id: The ID of the QA scorecard revision or an alias such as 'latest'.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/qaScorecards/"
        f"{qa_scorecard_id}/revisions/{qa_scorecard_revision_id}"
    )

    request = contact_center_insights_v1.GetQaScorecardRevisionRequest(
        name=name,
    )

    try:
        response = client.get_qa_scorecard_revision(request=request)
        print(f"Retrieved QA scorecard revision: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the QA scorecard and revision exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetQaScorecardRevision request failed for revision {qa_scorecard_revision_id} "
            f"of scorecard {qa_scorecard_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END contactcenterinsights_v1_contactcenterinsights_qascorecardrevision_get]
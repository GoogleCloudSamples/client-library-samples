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

# [START contactcenterinsights_v1_contactcenterinsights_qascorecardrevision_create]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1


def create_qa_scorecard_revision(
    project_id: str,
    location_id: str,
    qa_scorecard_id: str,
    qa_scorecard_revision_id: str,
) -> None:
    """Create a QA scorecard revision.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, "us-central1").
        qa_scorecard_id: The identifier of the parent QA Scorecard.
        qa_scorecard_revision_id: Optional caller-specified ID for the revision.
    """
    # Configure the regional endpoint when targeting a regional location.
    if location_id != "global":
        client = contact_center_insights_v1.ContactCenterInsightsClient(
            client_options={
                "api_endpoint": f"{location_id}-contactcenterinsights.googleapis.com"
            }
        )
    else:
        client = contact_center_insights_v1.ContactCenterInsightsClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/qaScorecards/{qa_scorecard_id}"
    )
    qa_scorecard_revision = contact_center_insights_v1.QaScorecardRevision()

    request = contact_center_insights_v1.CreateQaScorecardRevisionRequest(
        parent=parent,
        qa_scorecard_revision=qa_scorecard_revision,
        qa_scorecard_revision_id=qa_scorecard_revision_id,
    )

    try:
        response = client.create_qa_scorecard_revision(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create QA scorecard revision for "
            f"project_id={project_id} location_id={location_id} "
            f"qa_scorecard_id={qa_scorecard_id} "
            f"qa_scorecard_revision_id={qa_scorecard_revision_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END contactcenterinsights_v1_contactcenterinsights_qascorecardrevision_create]
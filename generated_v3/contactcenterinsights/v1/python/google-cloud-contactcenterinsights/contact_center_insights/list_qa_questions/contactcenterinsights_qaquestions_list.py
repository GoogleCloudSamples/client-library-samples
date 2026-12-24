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

# [START contactcenterinsights_v1_contactcenterinsights_qaquestions_list]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def list_qa_questions(
    project_id: str,
    location_id: str,
    qa_scorecard_id: str,
    revision_id: str,
) -> None:
    """List QA questions in a scorecard revision.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        qa_scorecard_id: The ID of the QA scorecard.
        revision_id: The revision ID of the QA scorecard revision, or a revision alias like 'latest'.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"qaScorecards/{qa_scorecard_id}/revisions/{revision_id}"
    )

    request = contact_center_insights_v1.ListQaQuestionsRequest(
        parent=parent,
    )

    try:
        response = client.list_qa_questions(request=request)

        for question in response:
            print(f"Name: {question.name}")
            print(f"Question Body: {question.question_body}")
            print(f"Order: {question.order}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list QA questions for project_id={project_id}, "
            f"location_id={location_id}, qa_scorecard_id={qa_scorecard_id}, "
            f"revision_id={revision_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_qaquestions_list]
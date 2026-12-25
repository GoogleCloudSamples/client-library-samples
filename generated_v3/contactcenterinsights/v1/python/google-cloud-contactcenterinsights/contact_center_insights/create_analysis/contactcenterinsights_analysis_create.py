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

# [START contactcenterinsights_v1_contactcenterinsights_analysis_create]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def create_analysis(project_id: str, location_id: str, conversation_id: str) -> None:
    """Use the create_analysis method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID, such as 'us-central1'.
        conversation_id: The ID of an existing conversation to analyze. This may be caller-specified or server-generated when created; obtain it from an existing conversation resource.
    """
    analysis = contact_center_insights_v1.Analysis()
    parent = f"projects/{project_id}/locations/{location_id}/conversations/{conversation_id}"

    try:
        # CreateAnalysis starts a long-running operation that analyzes the conversation transcript
        operation = client.create_analysis(parent=parent, analysis=analysis)
        response = operation.result()
        print(f"Created analysis: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the conversation exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check whether an analysis already exists for this conversation: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateAnalysis request failed for conversation {conversation_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END contactcenterinsights_v1_contactcenterinsights_analysis_create]
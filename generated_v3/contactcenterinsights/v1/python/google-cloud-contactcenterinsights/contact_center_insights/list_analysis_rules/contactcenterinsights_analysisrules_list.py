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

# [START contactcenterinsights_v1_contactcenterinsights_analysisrules_list]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def list_analysis_rules(project_id: str, location_id: str) -> None:
    """Lists analysis rules for a specific project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = contact_center_insights_v1.ListAnalysisRulesRequest(
        parent=parent,
    )

    try:
        response = client.list_analysis_rules(request=request)
        for rule in response:
            print(f"Rule name: {rule.name}")
            print(f"Display name: {rule.display_name}")
            print(f"Create time: {rule.create_time}")
            print(f"Active: {rule.active}")
            print(f"Analysis percentage: {rule.analysis_percentage}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_analysis_rules failed for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_analysisrules_list]
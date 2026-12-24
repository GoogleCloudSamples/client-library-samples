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

# [START contactcenterinsights_v1_contactcenterinsights_analysisrule_update]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1
from google.protobuf import field_mask_pb2

client = contact_center_insights_v1.ContactCenterInsightsClient()


def update_analysis_rule(
    project_id: str, location_id: str, analysis_rule_id: str
) -> None:
    """Updates an existing analysis rule.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        analysis_rule_id: The server-generated ID of the analysis rule to update.
    """
    analysis_rule = contact_center_insights_v1.AnalysisRule(
        name=f"projects/{project_id}/locations/{location_id}/analysisRules/{analysis_rule_id}",
        display_name="Updated analysis rule display name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_analysis_rule(
            analysis_rule=analysis_rule,
            update_mask=update_mask,
        )
        print(f"Updated analysis rule: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Creation date: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update analysis rule {analysis_rule_id} in {project_id}/{location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_analysisrule_update]
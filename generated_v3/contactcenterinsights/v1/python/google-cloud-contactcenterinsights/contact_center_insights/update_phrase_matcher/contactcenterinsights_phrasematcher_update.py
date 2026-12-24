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

# [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_update]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1
from google.protobuf import field_mask_pb2

client = contact_center_insights_v1.ContactCenterInsightsClient()


def update_phrase_matcher(
    project_id: str, location_id: str, phrase_matcher_id: str
) -> None:
    """Use the update_phrase_matcher method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location identifier (for example, 'us-central1').
        phrase_matcher_id: The server-generated ID of the phrase matcher to
          update, retrieved from an existing phrase matcher resource.
    """
    phrase_matcher = contact_center_insights_v1.PhraseMatcher(
        name=f"projects/{project_id}/locations/{location_id}/phraseMatchers/{phrase_matcher_id}",
        display_name="Updated Phrase Matcher",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_phrase_matcher(
            phrase_matcher=phrase_matcher,
            update_mask=update_mask,
        )
        print(f"Updated phrase matcher: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdatePhraseMatcher failed for phrase matcher {phrase_matcher_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_update]
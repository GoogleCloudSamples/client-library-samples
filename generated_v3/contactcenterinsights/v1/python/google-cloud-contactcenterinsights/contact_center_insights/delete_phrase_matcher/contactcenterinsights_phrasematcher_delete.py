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

# [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def delete_phrase_matcher(project_id: str, location_id: str, phrase_matcher_id: str) -> None:
    """Deletes a phrase matcher.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, 'us-central1').
        phrase_matcher_id: The identifier of the phrase matcher to delete, sourced from an existing PhraseMatcher resource.
    """
    name = f"projects/{project_id}/locations/{location_id}/phraseMatchers/{phrase_matcher_id}"

    try:
        client.delete_phrase_matcher(name=name)
        print(f"Deleted phrase matcher: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete phrase matcher {phrase_matcher_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]
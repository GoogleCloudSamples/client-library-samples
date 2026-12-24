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

# [START cloudquotas_v1_cloudquotas_quotapreference_get]
import sys

import google.api_core.exceptions
from google.cloud import cloudquotas_v1

client = cloudquotas_v1.CloudQuotasClient()


def get_quota_preference(
    project_id: str, location_id: str, quota_preference_id: str
) -> None:
    """Retrieves an existing quota preference.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the quota preference. Cloud Quotas API requires 'global'.
        quota_preference_id: The ID of the quota preference to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/quotaPreferences/{quota_preference_id}"

    try:
        response = client.get_quota_preference(name=name)
        print(f"Retrieved quota preference: {response.name}")
        print(f"Preferred value: {response.quota_config.preferred_value}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetQuotaPreference request failed for quota preference {quota_preference_id} in location {location_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudquotas_v1_cloudquotas_quotapreference_get]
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

# [START cloudquotas_v1beta_cloudquotas_quotapreference_update]
import sys

import google.api_core.exceptions
from google.cloud import cloudquotas_v1beta
from google.protobuf import field_mask_pb2


def update_quota_preference(
    project_id: str, location_id: str, quota_preference_id: str
) -> None:
    """Updates an existing quota preference justification.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the quota preference. Cloud Quotas requires 'global'.
        quota_preference_id: The resource ID of the existing quota preference to update.
    """
    client = cloudquotas_v1beta.CloudQuotasClient()
    quota_preference_name = (
        f"projects/{project_id}/locations/{location_id}/quotaPreferences/{quota_preference_id}"
    )

    update_mask = field_mask_pb2.FieldMask(paths=["justification"])

    try:
        existing = client.get_quota_preference(name=quota_preference_name)
        quota_preference = cloudquotas_v1beta.QuotaPreference(
            name=quota_preference_name,
            service=existing.service,
            quota_id=existing.quota_id,
            dimensions=existing.dimensions,
            justification="Updated justification for quota preference request.",
            quota_config=cloudquotas_v1beta.QuotaConfig(
                preferred_value=existing.quota_config.preferred_value
            ),
        )
        response = client.update_quota_preference(
            quota_preference=quota_preference,
            update_mask=update_mask,
        )
        print(f"Updated quota preference: {response.name}")
        print(f"Current justification: {response.justification}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update quota preference {quota_preference_id} "
            f"in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END cloudquotas_v1beta_cloudquotas_quotapreference_update]
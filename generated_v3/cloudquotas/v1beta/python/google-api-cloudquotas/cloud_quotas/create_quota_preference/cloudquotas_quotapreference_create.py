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

# [START cloudquotas_v1beta_cloudquotas_quotapreference_create]
import sys

import google.api_core.exceptions
from google.cloud import cloudquotas_v1beta


def create_quota_preference(
    project_id: str, location_id: str, quota_preference_id: str
) -> None:
    """Creates a quota preference in Cloud Quotas.

    Args:
        project_id: Target Google Cloud project identifier.
        location_id: Location identifier, required to be 'global'.
        quota_preference_id: Client-specified identifier for the quota preference.
    """
    client = cloudquotas_v1beta.CloudQuotasClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    quota_preference = cloudquotas_v1beta.QuotaPreference(
        service="compute.googleapis.com",
        quota_id="CPUS-per-project-region",
        quota_config=cloudquotas_v1beta.QuotaConfig(preferred_value=100),
        dimensions={"region": "us-east4"},
        justification="Production workload capacity requirement",
        contact_email="example-user@example.com",
    )

    request = cloudquotas_v1beta.CreateQuotaPreferenceRequest(
        parent=parent,
        quota_preference_id=quota_preference_id,
        quota_preference=quota_preference,
        ignore_safety_checks=[
            cloudquotas_v1beta.QuotaSafetyCheck.QUOTA_DECREASE_PERCENTAGE_TOO_HIGH,
            cloudquotas_v1beta.QuotaSafetyCheck.QUOTA_DECREASE_BELOW_USAGE,
        ],
    )

    try:
        response = client.create_quota_preference(request=request)
        print(f"Created quota preference: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create quota preference {quota_preference_id} in {parent}: {error}",
            file=sys.stderr,
        )
        raise
# [END cloudquotas_v1beta_cloudquotas_quotapreference_create]
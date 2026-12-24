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

# [START bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datapolicies_v2beta1


def create_data_policy(
    location_id: str, data_policy_id: str, project_id: str
) -> None:
    """Create a BigQuery data policy.

    Args:
        location_id: Google Cloud region where the data policy is created (for
          example, 'us-central1').
        data_policy_id: Caller-assigned identifier for the data policy.
        project_id: Google Cloud project ID.
    """
    client = bigquery_datapolicies_v2beta1.DataPolicyServiceClient()

    # The API requires data policy IDs to contain only letters, numbers, and underscores under 200 characters.
    data_policy_id = "".join(
        char if char.isalnum() or char == "_" else "_" for char in data_policy_id
    )[:200]
    if not data_policy_id:
        data_policy_id = "example_data_policy"

    parent = f"projects/{project_id}/locations/{location_id}"
    data_policy = bigquery_datapolicies_v2beta1.DataPolicy(
        data_policy_type=bigquery_datapolicies_v2beta1.DataPolicy.DataPolicyType.DATA_MASKING_POLICY,
        data_masking_policy=bigquery_datapolicies_v2beta1.DataMaskingPolicy(
            predefined_expression=bigquery_datapolicies_v2beta1.DataMaskingPolicy.PredefinedExpression.DEFAULT_MASKING_VALUE
        ),
    )

    try:
        response = client.create_data_policy(
            parent=parent,
            data_policy=data_policy,
            data_policy_id=data_policy_id,
        )
        print(f"Created data policy: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: create_data_policy failed for project_id={project_id} "
            f"location_id={location_id} data_policy_id={data_policy_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_create]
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

# [START bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datapolicies_v2beta1
from google.protobuf import field_mask_pb2

client = bigquery_datapolicies_v2beta1.DataPolicyServiceClient()


def update_data_policy(project_id: str, location_id: str, data_policy_id: str) -> None:
    """Updates the data masking rule for an existing BigQuery data policy.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region (for example, 'us-central1' or 'us').
        data_policy_id: The identifier of the existing data policy to update.
    """
    policy_name = f"projects/{project_id}/locations/{location_id}/dataPolicies/{data_policy_id}"

    try:
        existing_policy = client.get_data_policy(name=policy_name)
        data_policy = bigquery_datapolicies_v2beta1.DataPolicy(
            name=policy_name,
            etag=existing_policy.etag,
            data_masking_policy=bigquery_datapolicies_v2beta1.DataMaskingPolicy(
                predefined_expression=bigquery_datapolicies_v2beta1.DataMaskingPolicy.PredefinedExpression.ALWAYS_NULL
            ),
        )
        update_mask = field_mask_pb2.FieldMask(paths=["data_masking_policy"])

        response = client.update_data_policy(
            data_policy=data_policy,
            update_mask=update_mask,
        )
        print(f"Data Policy ID: {response.data_policy_id}")
        print(f"Updated data policy: {response.name}")
        print(f"Data masking expression: {response.data_masking_policy.predefined_expression.name}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to update data policy {data_policy_id} in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_update]
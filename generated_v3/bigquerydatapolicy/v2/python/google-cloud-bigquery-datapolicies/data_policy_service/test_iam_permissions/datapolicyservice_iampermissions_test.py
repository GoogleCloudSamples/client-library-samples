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

# [START bigquerydatapolicy_v2_datapolicyservice_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datapolicies_v2

client = bigquery_datapolicies_v2.DataPolicyServiceClient()


def test_iam_permissions(
    project_id: str, location_id: str, data_policy_id: str
) -> None:
    """Tests IAM permissions for a BigQuery data policy.

    Args:
        project_id: The Google Cloud project ID hosting the data policy.
        location_id: The location or region where the data policy resides.
        data_policy_id: The identifier of the data policy.
    """
    permissions = [
        "bigquery.dataPolicies.get",
        "bigquery.dataPolicies.setIamPolicy",
    ]
    resource = (
        f"projects/{project_id}/locations/{location_id}/dataPolicies/{data_policy_id}"
    )

    try:
        response = client.test_iam_permissions(
            request={
                "resource": resource,
                "permissions": permissions,
            }
        )
        print(f"Permissions granted: {list(response.permissions)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to test IAM permissions for project_id={project_id} "
            f"location_id={location_id} data_policy_id={data_policy_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatapolicy_v2_datapolicyservice_test_iam_permissions]
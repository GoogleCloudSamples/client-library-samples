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

# [START analyticshub_v1_analyticshubservice_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1
from google.iam.v1 import iam_policy_pb2

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def test_iam_permissions(
    project_id: str, location_id: str, data_exchange_id: str
) -> None:
    """Test IAM permissions for an Analytics Hub data exchange.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the data exchange.
        data_exchange_id: The ID of the data exchange to test permissions for.
    """
    permissions = ["analyticshub.dataExchanges.get"]
    resource = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dataExchanges/{data_exchange_id}"
    )

    request = iam_policy_pb2.TestIamPermissionsRequest(
        resource=resource,
        permissions=permissions,
    )

    try:
        response = client.test_iam_permissions(request=request)
        print(f"Allowed permissions: {response.permissions}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: TestIamPermissions request failed for data exchange "
            f"{data_exchange_id} in location {location_id} and project "
            f"{project_id}: {e}",
            file=sys.stderr,
        )
# [END analyticshub_v1_analyticshubservice_test_iam_permissions]
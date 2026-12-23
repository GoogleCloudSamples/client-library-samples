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

# [START analyticshub_v1beta1_analyticshubservice_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1

client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()


def test_iam_permissions(
    project_id: str, location_id: str, data_exchange_id: str
) -> None:
    """Tests IAM permissions on an Analytics Hub data exchange.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the Analytics Hub data exchange (for example, 'us'
          or 'us-central1').
        data_exchange_id: The ID of the data exchange to test IAM permissions on.
    """
    resource = (
        f"projects/{project_id}/locations/{location_id}/dataExchanges/{data_exchange_id}"
    )
    permissions = ["analyticshub.dataExchanges.get"]

    try:
        response = client.test_iam_permissions(
            request={
                "resource": resource,
                "permissions": permissions,
            }
        )
        print(f"Granted permissions: {response.permissions}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to test IAM permissions for project_id={project_id}, "
            f"location_id={location_id}, data_exchange_id={data_exchange_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_test_iam_permissions]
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

# [START analyticshub_v1beta1_analyticshubservice_iampolicy_get]
import sys

from google.api_core import exceptions
from google.cloud import bigquery_data_exchange_v1beta1


def get_iam_policy(project_id: str, location_id: str, data_exchange_id: str) -> None:
    """Retrieves the IAM policy for a data exchange.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region of the data exchange.
        data_exchange_id: The ID of the data exchange.
    """
    client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()

    resource = (
        f"projects/{project_id}/locations/{location_id}/dataExchanges/{data_exchange_id}"
    )

    try:
        policy = client.get_iam_policy(request={"resource": resource})
        print(f"Retrieved IAM policy for resource: {resource}")
        for binding in policy.bindings:
            print(f"Role: {binding.role}")
            print(f"Members: {', '.join(binding.members)}")
    except exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get IAM policy for data exchange {data_exchange_id} "
            f"in project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_iampolicy_get]
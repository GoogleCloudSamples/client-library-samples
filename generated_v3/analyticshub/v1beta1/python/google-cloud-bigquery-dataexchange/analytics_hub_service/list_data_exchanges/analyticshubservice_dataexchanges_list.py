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

# [START analyticshub_v1beta1_analyticshubservice_dataexchanges_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1


def list_data_exchanges(project_id: str, location_id: str) -> None:
    """Lists data exchanges in a given project and location.

    Args:
        project_id: Google Cloud project identifier from which to list data exchanges.
        location_id: Geographic location of the data exchanges (for example, 'US' or 'us-central1').
    """
    client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = bigquery_data_exchange_v1beta1.ListDataExchangesRequest(parent=parent)

    try:
        response = client.list_data_exchanges(request=request)
        for exchange in response:
            print(f"Data exchange name: {exchange.name}")
            print(f"Display name: {exchange.display_name}")
            print(f"Description: {exchange.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list data exchanges in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_dataexchanges_list]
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

# [START analyticshub_v1beta1_analyticshubservice_dataexchange_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_data_exchange_v1beta1


def get_data_exchange(
    project_id: str, location_id: str, data_exchange_id: str
) -> None:
    """Retrieves an existing data exchange.

    Args:
        project_id: Google Cloud project ID hosting the data exchange.
        location_id: Geographic location of the data exchange (for example, 'US'
          or 'us-central1').
        data_exchange_id: ID of the data exchange to retrieve.
    """
    client = bigquery_data_exchange_v1beta1.AnalyticsHubServiceClient()

    name = f"projects/{project_id}/locations/{location_id}/dataExchanges/{data_exchange_id}"

    request = bigquery_data_exchange_v1beta1.GetDataExchangeRequest(
        name=name,
    )

    try:
        response = client.get_data_exchange(request=request)
        print(f"Data exchange retrieved: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get data exchange {data_exchange_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1beta1_analyticshubservice_dataexchange_get]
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

# [START analyticshub_v1_analyticshubservice_querytemplate_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def get_query_template(
    project_id: str,
    location_id: str,
    data_exchange_id: str,
    query_template_id: str,
) -> None:
    """Retrieve an Analytics Hub query template.

    Args:
        project_id: The Google Cloud project ID containing the data exchange and query template.
        location_id: The Google Cloud region or multi-region of the data exchange.
        data_exchange_id: The ID of the parent data exchange.
        query_template_id: The ID of the query template to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dataExchanges/{data_exchange_id}/queryTemplates/{query_template_id}"
    )

    request = bigquery_analyticshub_v1.GetQueryTemplateRequest(name=name)

    try:
        response = client.get_query_template(request=request)
        print(f"Retrieved query template: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve query template {query_template_id} "
            f"in data exchange {data_exchange_id} (project={project_id}, "
            f"location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END analyticshub_v1_analyticshubservice_querytemplate_get]
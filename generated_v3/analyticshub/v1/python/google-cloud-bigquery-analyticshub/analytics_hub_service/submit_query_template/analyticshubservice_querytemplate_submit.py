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

# [START analyticshub_v1_analyticshubservice_submit_query_template]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_analyticshub_v1

client = bigquery_analyticshub_v1.AnalyticsHubServiceClient()


def submit_query_template(
    project_id: str,
    location_id: str,
    data_exchange_id: str,
    query_template_id: str,
) -> None:
    """Submit a query template for approval in an Analytics Hub data exchange.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location (for example, us-central1) of the
          data exchange.
        data_exchange_id: The ID of the data exchange containing the query
          template.
        query_template_id: The ID of the query template to submit for approval.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/dataExchanges/"
        f"{data_exchange_id}/queryTemplates/{query_template_id}"
    )

    request = bigquery_analyticshub_v1.SubmitQueryTemplateRequest(
        name=name,
    )

    try:
        response = client.submit_query_template(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to submit query template '{query_template_id}' "
            f"in data exchange '{data_exchange_id}' (project '{project_id}', "
            f"location '{location_id}'): {err}",
            file=sys.stderr,
        )
        raise


# [END analyticshub_v1_analyticshubservice_submit_query_template]
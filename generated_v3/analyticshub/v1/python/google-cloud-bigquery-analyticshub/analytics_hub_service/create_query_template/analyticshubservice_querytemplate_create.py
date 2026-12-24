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

# [START analyticshub_v1_analyticshubservice_querytemplate_create]
import sys

import google.auth
import google.auth.transport.requests
from google.api_core import exceptions
from google.cloud import bigquery_analyticshub_v1


def create_query_template(
    query_template_id: str,
    project_id: str,
    location_id: str,
    data_exchange_id: str,
) -> None:
    """Creates a query template in a BigQuery Analytics Hub data exchange.

    Args:
        query_template_id: Identifier for the QueryTemplate to create.
        project_id: Google Cloud project ID hosting the parent DataExchange.
        location_id: Geographic location of the parent DataExchange (for example, 'us').
        data_exchange_id: Resource ID of the parent DataExchange.
    """
    credentials, _ = google.auth.default(
        scopes=["https://www.googleapis.com/auth/cloud-platform"]
    )
    credentials.refresh(google.auth.transport.requests.Request())
    primary_contact = getattr(credentials, "service_account_email", None)
    if not primary_contact or primary_contact == "default":
        session = google.auth.transport.requests.AuthorizedSession(credentials)
        token_info = session.get(
            "https://oauth2.googleapis.com/tokeninfo",
            params={"access_token": credentials.token},
            timeout=10,
        ).json()
        primary_contact = token_info.get("email", "")

    client = bigquery_analyticshub_v1.AnalyticsHubServiceClient(
        credentials=credentials
    )

    routine = bigquery_analyticshub_v1.Routine(
        routine_type=bigquery_analyticshub_v1.Routine.RoutineType.TABLE_VALUED_FUNCTION,
        definition_body=f"{query_template_id}() AS (SELECT 1 AS value)",
    )
    query_template = bigquery_analyticshub_v1.QueryTemplate(
        display_name="Example Query Template",
        description="Analyzes data exchange usage metrics",
        primary_contact=primary_contact,
        routine=routine,
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"dataExchanges/{data_exchange_id}"
    )

    try:
        response = client.create_query_template(
            parent=parent,
            query_template_id=query_template_id,
            query_template=query_template,
        )
        print(f"Created query template: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"State: {response.state.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create query template {query_template_id} in "
            f"project={project_id}, location={location_id}, "
            f"data_exchange={data_exchange_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END analyticshub_v1_analyticshubservice_querytemplate_create]
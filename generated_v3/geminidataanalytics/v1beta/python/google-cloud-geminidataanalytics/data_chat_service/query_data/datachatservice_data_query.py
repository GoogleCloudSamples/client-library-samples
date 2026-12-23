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

# [START geminidataanalytics_v1beta_datachatservice_query_data]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1beta


def query_data(project_id: str, location_id: str) -> None:
    """Queries BigQuery data using natural language prompts.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
    """
    client = geminidataanalytics_v1beta.DataChatServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    prompt = "What are the top 5 best selling products this month?"

    table_reference = geminidataanalytics_v1beta.BigQueryTableReference(
        project_id=project_id,
        dataset_id="ecommerce_data",
        table_id="orders",
    )
    datasource_references = geminidataanalytics_v1beta.DatasourceReferences(
        bq=geminidataanalytics_v1beta.BigQueryTableReferences(
            table_references=[table_reference]
        )
    )
    context = geminidataanalytics_v1beta.QueryDataContext(
        datasource_references=datasource_references
    )

    try:
        response = client.query_data(
            request=geminidataanalytics_v1beta.QueryDataRequest(
                parent=parent,
                prompt=prompt,
                context=context,
            )
        )
        print(f"Query data response: {response}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: query_data failed for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1beta_datachatservice_query_data]
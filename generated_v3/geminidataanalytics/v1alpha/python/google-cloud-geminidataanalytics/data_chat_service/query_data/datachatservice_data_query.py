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

# [START geminidataanalytics_v1alpha_datachatservice_query_data]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1alpha


def query_data(project_id: str, location_id: str) -> None:
    """Queries data using natural language prompts against configured data sources.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service and data sources are located (for example, 'us-central1').
    """
    client = geminidataanalytics_v1alpha.DataChatServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    context = geminidataanalytics_v1alpha.QueryDataContext(
        datasource_references=geminidataanalytics_v1alpha.DatasourceReferences(
            bq=geminidataanalytics_v1alpha.BigQueryTableReferences(
                table_references=[
                    geminidataanalytics_v1alpha.BigQueryTableReference(
                        project_id=project_id,
                        dataset_id="example_dataset",
                        table_id="example_table",
                    )
                ]
            )
        )
    )
    prompt = "What are the top 5 best selling products this month?"

    request = geminidataanalytics_v1alpha.QueryDataRequest(
        parent=parent,
        context=context,
        prompt=prompt,
    )

    try:
        response = client.query_data(request=request)
        print(f"Query data response: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to query data for project={project_id}, location={location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1alpha_datachatservice_query_data]
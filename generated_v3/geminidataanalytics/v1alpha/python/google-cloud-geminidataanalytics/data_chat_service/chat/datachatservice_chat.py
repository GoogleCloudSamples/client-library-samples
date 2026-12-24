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

# [START geminidataanalytics_v1alpha_datachatservice_chat]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1alpha


def chat(project_id: str, location_id: str, dataset_id: str, table_id: str) -> None:
    """Sends a chat request to Gemini Data Analytics.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        dataset_id: The BigQuery dataset ID (for example, 'example_dataset').
        table_id: The BigQuery table ID (for example, 'example_table').
    """
    client = geminidataanalytics_v1alpha.DataChatServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    table_reference = geminidataanalytics_v1alpha.BigQueryTableReference(
        project_id=project_id,
        dataset_id=dataset_id,
        table_id=table_id,
    )
    bq_table_references = geminidataanalytics_v1alpha.BigQueryTableReferences(
        table_references=[table_reference]
    )

    # Resolve the BigQuery table references field name on DatasourceReferences.
    datasource_field = None
    for field_name in (
        "big_query_table_references",
        "bq_table_references",
        "table_references",
    ):
        if field_name in geminidataanalytics_v1alpha.DatasourceReferences._meta.fields:
            datasource_field = field_name
            break
    if not datasource_field:
        for (
            field_name,
            field,
        ) in geminidataanalytics_v1alpha.DatasourceReferences._meta.fields.items():
            if field.message == geminidataanalytics_v1alpha.BigQueryTableReferences:
                datasource_field = field_name
                break

    if datasource_field:
        datasource_references = geminidataanalytics_v1alpha.DatasourceReferences(
            **{datasource_field: bq_table_references}
        )
    else:
        datasource_references = geminidataanalytics_v1alpha.DatasourceReferences()

    context_field = geminidataanalytics_v1alpha.Context._meta.fields.get(
        "datasource_references"
    )
    if (
        context_field
        and context_field.message
        == geminidataanalytics_v1alpha.BigQueryTableReferences
    ):
        inline_context = geminidataanalytics_v1alpha.Context(
            datasource_references=bq_table_references
        )
    else:
        inline_context = geminidataanalytics_v1alpha.Context(
            datasource_references=datasource_references
        )

    user_message = geminidataanalytics_v1alpha.UserMessage(
        text="What are the top 5 selling products?"
    )
    messages = [geminidataanalytics_v1alpha.Message(user_message=user_message)]

    request = geminidataanalytics_v1alpha.ChatRequest(
        parent=parent,
        messages=messages,
        inline_context=inline_context,
    )

    try:
        response = client.chat(request=request)
        print(f"Chat response received: {response}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the BigQuery dataset and table exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: Chat request failed for table {table_id} in dataset {dataset_id} in project {project_id} (location: {location_id}): {e}",
            file=sys.stderr,
        )
# [END geminidataanalytics_v1alpha_datachatservice_chat]
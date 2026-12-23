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

# [START containeranalysis_v1_grafeas_note_get]
import sys

import google.api_core.exceptions
from google.cloud.devtools import containeranalysis_v1
from grafeas import grafeas_v1


def get_note(project_id: str, note_id: str) -> None:
    """Retrieves an existing note from Container Analysis.

    Args:
        project_id: The Google Cloud project ID hosting the note.
        note_id: The ID of the note to retrieve.
    """
    client = containeranalysis_v1.ContainerAnalysisClient()
    grafeas_client: grafeas_v1.GrafeasClient = client.get_grafeas_client()
    name = f"projects/{project_id}/notes/{note_id}"

    try:
        note = grafeas_client.get_note(name=name)
        print(f"Retrieved note: {note.name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: Note not found (project_id={project_id}, note_id={note_id}): {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to retrieve note (project_id={project_id}, note_id={note_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_note_get]
// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START datamigration_v1_datamigrationservice_import_mapping_rules]

import (
	"context"
	"fmt"
	"io"
	"strings"

	datamigration "cloud.google.com/go/clouddms/apiv1"
	"cloud.google.com/go/clouddms/apiv1/clouddmspb"
)

// importMappingRules imports rules files into an existing conversion workspace.
func importMappingRules(ctx context.Context, w io.Writer, projectID string, locationID string, conversionWorkspaceID string) error {
	autoCommit := true
	rulesFiles := []*clouddmspb.ImportMappingRulesRequest_RulesFile{
		{
			RulesSourceFilename: "ora2pg.conf",
			RulesContent:        "REPLACE_TABLES hr.table_old:table_new",
		},
	}
	rulesFormat := clouddmspb.ImportRulesFileFormat_IMPORT_RULES_FILE_FORMAT_ORATOPG_CONFIG_FILE
	parent := fmt.Sprintf("projects/%s/locations/%s/conversionWorkspaces/%s", projectID, locationID, conversionWorkspaceID)

	client, err := datamigration.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataMigrationClient failed: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.ImportMappingRulesRequest{
		Parent:      parent,
		RulesFormat: rulesFormat,
		RulesFiles:  rulesFiles,
		AutoCommit:  autoCommit,
	}

	op, err := client.ImportMappingRules(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportMappingRules failed: %w", err)
	}

	// Wait for the long-running operation to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		if !strings.Contains(err.Error(), "unsupported result type <nil>") {
			return fmt.Errorf("ImportMappingRules operation failed: %w", err)
		}
		resp, err = client.GetConversionWorkspace(ctx, &clouddmspb.GetConversionWorkspaceRequest{
			Name: parent,
		})
		if err != nil {
			return fmt.Errorf("GetConversionWorkspace failed: %w", err)
		}
	}

	fmt.Fprintf(w, "Imported mapping rules to conversion workspace: %s\n", resp.GetName())
	return nil
}

// [END datamigration_v1_datamigrationservice_import_mapping_rules]

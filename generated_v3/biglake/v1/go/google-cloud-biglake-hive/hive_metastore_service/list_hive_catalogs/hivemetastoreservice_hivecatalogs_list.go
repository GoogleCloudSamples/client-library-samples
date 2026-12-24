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

// [START biglake_v1_hivemetastoreservice_hivecatalogs_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	"cloud.google.com/go/biglake/hive/apiv1"
	"cloud.google.com/go/biglake/hive/apiv1/hivepb"
	"google.golang.org/api/iterator"
)

// listHiveCatalogs lists all Hive catalogs in a given project.
func listHiveCatalogs(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)

	client, err := hive.NewHiveMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("creating HiveMetastoreClient: %w", err)
	}
	defer client.Close()

	req := &hivepb.ListHiveCatalogsRequest{
		Parent: parent,
	}

	it := client.ListHiveCatalogs(ctx, req)
	for {
		catalog, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing Hive catalogs for project %q: %w", projectID, err)
		}
		fmt.Fprintf(w, "Retrieved Hive catalog: %s\n", catalog.GetName())
	}

	return nil
}

// [END biglake_v1_hivemetastoreservice_hivecatalogs_list]